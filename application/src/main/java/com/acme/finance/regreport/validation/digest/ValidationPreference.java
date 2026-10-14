package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;

/** One validation preference, with what the planners need to act on it. */
public final class ValidationPreference {
    private String code;
    private String label;
    private int updatedAt;
    private double interestRate;
    private String checksum;
    private ValidationPreferenceStatus status;

    public ValidationPreference(
            String code,
            String label,
            int updatedAt,
            double interestRate,
            String checksum,
            ValidationPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public ValidationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationPreferenceStatus.APPROVED || next == ValidationPreferenceStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ValidationPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((interestRate + (double) updatedAt) * 100.0) / 100.0;
    }

    public ValidationPreference copy() {
        return new ValidationPreference(code, label, updatedAt, interestRate, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
