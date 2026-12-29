package com.expensetracker.transactionservice.transaction;
import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.time.LocalDate;
public record TransactionRequest(@NotBlank String title,@Positive BigDecimal amount,@NotBlank String type,@NotNull Long categoryId,@NotNull LocalDate transactionDate){}
