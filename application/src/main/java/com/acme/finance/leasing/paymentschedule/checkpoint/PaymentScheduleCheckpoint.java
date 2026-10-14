package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule checkpoint and its current status. */
public final class PaymentScheduleCheckpoint {
    private final String code;
    private String title;
    private String contactEmail;
    private int expiresAt;
    private final int batchSize;
    private final int quantity;
    private int version;
    private final double principal;
    private final int graceDays;
    private String category;
    private PaymentScheduleCheckpointStatus status;

    public PaymentScheduleCheckpoint(
            String code,
            String title,
            String contactEmail,
            int expiresAt,
            int batchSize,
            int quantity,
            int version,
            double principal,
            int graceDays,
            String category,
            PaymentScheduleCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.expiresAt = expiresAt;
        this.batchSize = batchSize;
        this.quantity = quantity;
        this.version = version;
        this.principal = principal;
        this.graceDays = graceDays;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public PaymentScheduleCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PaymentScheduleCheckpointStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == PaymentScheduleCheckpointStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PaymentScheduleCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "payment schedule checkpoint", code);
    }

    public double projectedValue() {
        return Math.round(((double) quantity - (double) batchSize) * 100.0) / 100.0;
    }

    public PaymentScheduleCheckpoint copy() {
        return new PaymentScheduleCheckpoint(
                code,
                title,
                contactEmail,
                expiresAt,
                batchSize,
                quantity,
                version,
                principal,
                graceDays,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
