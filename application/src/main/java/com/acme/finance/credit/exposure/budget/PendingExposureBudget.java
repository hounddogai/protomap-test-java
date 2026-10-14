package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.text.Text;

/** The record of a pending exposure budget and its current status. */
public final class PendingExposureBudget {
    private final String code;
    private String title;
    private int durationMinutes;
    private final double ratio;
    private String ownerId;
    private final String phone;
    private final int batchSize;
    private final String ledgerCode;
    private final boolean approved;
    private final String timezone;
    private int quantity;
    private PendingExposureBudgetStatus status;

    public PendingExposureBudget(
            String code,
            String title,
            int durationMinutes,
            double ratio,
            String ownerId,
            String phone,
            int batchSize,
            String ledgerCode,
            boolean approved,
            String timezone,
            int quantity,
            PendingExposureBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.ratio = ratio;
        this.ownerId = ownerId;
        this.phone = phone;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
        this.approved = approved;
        this.timezone = timezone;
        this.quantity = quantity;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getRatio() {
        return ratio;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getPhone() {
        return phone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public PendingExposureBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PendingExposureBudgetStatus status) {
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

    public boolean canMoveTo(PendingExposureBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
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
                return next == PendingExposureBudgetStatus.SUSPENDED || next == PendingExposureBudgetStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingExposureBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending exposure budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending exposure budget", code);
    }

    public double netExposure() {
        return Math.round((double) quantity * ratio * 100.0) / 100.0;
    }

    public PendingExposureBudget copy() {
        return new PendingExposureBudget(
                code,
                title,
                durationMinutes,
                ratio,
                ownerId,
                phone,
                batchSize,
                ledgerCode,
                approved,
                timezone,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
