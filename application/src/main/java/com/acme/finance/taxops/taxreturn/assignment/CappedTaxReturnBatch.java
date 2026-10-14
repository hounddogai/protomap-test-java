package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a capped tax return batch and its current status. */
public final class CappedTaxReturnBatch {
    private final String code;
    private String label;
    private final double minimum;
    private final String glAccount;
    private final double amount;
    private int attempts;
    private final String locale;
    private CappedTaxReturnBatchStatus status;

    public CappedTaxReturnBatch(
            String code,
            String label,
            double minimum,
            String glAccount,
            double amount,
            int attempts,
            String locale,
            CappedTaxReturnBatchStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.amount = amount;
        this.attempts = attempts;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getAmount() {
        return amount;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getLocale() {
        return locale;
    }

    public CappedTaxReturnBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CappedTaxReturnBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedTaxReturnBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedTaxReturnBatchStatus.PENDING || next == CappedTaxReturnBatchStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CappedTaxReturnBatchStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedTaxReturnBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped tax return batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped tax return batch", code);
    }

    public double weightedVolume() {
        return Math.round((minimum + amount) * 100.0) / 100.0;
    }

    public CappedTaxReturnBatch copy() {
        return new CappedTaxReturnBatch(code, label, minimum, glAccount, amount, attempts, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
