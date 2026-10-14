package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;

/** The record of a pending statutory return score and its current status. */
public final class PendingStatutoryReturnScore {
    private String code;
    private String name;
    private int endsAt;
    private final double approvalLimit;
    private final String label;
    private String entityCode;
    private final int quantity;
    private final boolean approved;
    private final int graceDays;
    private PendingStatutoryReturnScoreStatus status;

    public PendingStatutoryReturnScore(
            String code,
            String name,
            int endsAt,
            double approvalLimit,
            String label,
            String entityCode,
            int quantity,
            boolean approved,
            int graceDays,
            PendingStatutoryReturnScoreStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.label = label;
        this.entityCode = entityCode;
        this.quantity = quantity;
        this.approved = approved;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PendingStatutoryReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PendingStatutoryReturnScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingStatutoryReturnScoreStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingStatutoryReturnScoreStatus.PUBLISHED || next == PendingStatutoryReturnScoreStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PendingStatutoryReturnScoreStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingStatutoryReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending statutory return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) quantity + approvalLimit) * 100.0) / 100.0;
    }

    public PendingStatutoryReturnScore copy() {
        return new PendingStatutoryReturnScore(
                code,
                name,
                endsAt,
                approvalLimit,
                label,
                entityCode,
                quantity,
                approved,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
