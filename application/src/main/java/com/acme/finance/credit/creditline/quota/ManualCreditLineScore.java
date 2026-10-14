package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;

/** A manual credit line score. Its code is unique within a tenant. */
public final class ManualCreditLineScore {
    private final String code;
    private final String label;
    private final String entityCode;
    private double approvalLimit;
    private final double maximum;
    private double amount;
    private int attempts;
    private final String description;
    private final String checksum;
    private final String phone;
    private ManualCreditLineScoreStatus status;

    public ManualCreditLineScore(
            String code,
            String label,
            String entityCode,
            double approvalLimit,
            double maximum,
            double amount,
            int attempts,
            String description,
            String checksum,
            String phone,
            ManualCreditLineScoreStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.approvalLimit = approvalLimit;
        this.maximum = maximum;
        this.amount = amount;
        this.attempts = attempts;
        this.description = description;
        this.checksum = checksum;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getDescription() {
        return description;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getPhone() {
        return phone;
    }

    public ManualCreditLineScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCreditLineScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualCreditLineScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ManualCreditLineScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualCreditLineScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual credit line score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round(maximum * amount * 100.0) / 100.0;
    }

    public ManualCreditLineScore copy() {
        return new ManualCreditLineScore(
                code,
                label,
                entityCode,
                approvalLimit,
                maximum,
                amount,
                attempts,
                description,
                checksum,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
