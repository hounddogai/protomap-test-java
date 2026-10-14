package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;

/** A manual purchase card checkpoint. Its code is unique within a tenant. */
public final class ManualPurchaseCardCheckpoint {
    private final String code;
    private String title;
    private String timezone;
    private final String summary;
    private final double budget;
    private final String ownerId;
    private final double approvalLimit;
    private final double fxRate;
    private ManualPurchaseCardCheckpointStatus status;

    public ManualPurchaseCardCheckpoint(
            String code,
            String title,
            String timezone,
            String summary,
            double budget,
            String ownerId,
            double approvalLimit,
            double fxRate,
            ManualPurchaseCardCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.summary = summary;
        this.budget = budget;
        this.ownerId = ownerId;
        this.approvalLimit = approvalLimit;
        this.fxRate = fxRate;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ManualPurchaseCardCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPurchaseCardCheckpointStatus status) {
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

    public boolean canMoveTo(ManualPurchaseCardCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualPurchaseCardCheckpointStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualPurchaseCardCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual purchase card checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round((fxRate + budget) * 100.0) / 100.0;
    }

    public ManualPurchaseCardCheckpoint copy() {
        return new ManualPurchaseCardCheckpoint(
                code,
                title,
                timezone,
                summary,
                budget,
                ownerId,
                approvalLimit,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
