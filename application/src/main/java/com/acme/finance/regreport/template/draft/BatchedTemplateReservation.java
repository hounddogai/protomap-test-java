package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;

/** One batched template reservation, with what the planners need to act on it. */
public final class BatchedTemplateReservation {
    private final String code;
    private final String name;
    private final String label;
    private final double discount;
    private final double exposure;
    private int updatedAt;
    private final int priority;
    private final double approvalLimit;
    private BatchedTemplateReservationStatus status;

    public BatchedTemplateReservation(
            String code,
            String name,
            String label,
            double discount,
            double exposure,
            int updatedAt,
            int priority,
            double approvalLimit,
            BatchedTemplateReservationStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.discount = discount;
        this.exposure = exposure;
        this.updatedAt = updatedAt;
        this.priority = priority;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public double getExposure() {
        return exposure;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getPriority() {
        return priority;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public BatchedTemplateReservationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTemplateReservationStatus status) {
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

    public boolean canMoveTo(BatchedTemplateReservationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedTemplateReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched template reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) updatedAt * (double) priority * 100.0) / 100.0;
    }

    public BatchedTemplateReservation copy() {
        return new BatchedTemplateReservation(
                code,
                name,
                label,
                discount,
                exposure,
                updatedAt,
                priority,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
