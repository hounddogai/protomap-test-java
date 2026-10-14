package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;

/** A tax lot plan. Its code is unique within a tenant. */
public final class TaxLotPlan {
    private final String code;
    private final String label;
    private final String timezone;
    private final boolean visible;
    private final int quantity;
    private int createdAt;
    private final String title;
    private final boolean archived;
    private final double threshold;
    private TaxLotPlanStatus status;

    public TaxLotPlan(
            String code,
            String label,
            String timezone,
            boolean visible,
            int quantity,
            int createdAt,
            String title,
            boolean archived,
            double threshold,
            TaxLotPlanStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.visible = visible;
        this.quantity = quantity;
        this.createdAt = createdAt;
        this.title = title;
        this.archived = archived;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public TaxLotPlanStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TaxLotPlanStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) quantity + (double) createdAt) * 100.0) / 100.0;
    }

    public TaxLotPlan copy() {
        return new TaxLotPlan(code, label, timezone, visible, quantity, createdAt, title, archived, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
