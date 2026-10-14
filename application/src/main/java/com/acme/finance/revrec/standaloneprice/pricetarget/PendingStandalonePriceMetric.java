package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;

/** A pending standalone price metric. Its code is unique within a tenant. */
public final class PendingStandalonePriceMetric {
    private final String code;
    private String title;
    private String costCenter;
    private final String unit;
    private final String category;
    private final double budget;
    private PendingStandalonePriceMetricStatus status;

    public PendingStandalonePriceMetric(
            String code,
            String title,
            String costCenter,
            String unit,
            String category,
            double budget,
            PendingStandalonePriceMetricStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.unit = unit;
        this.category = category;
        this.budget = budget;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getUnit() {
        return unit;
    }

    public String getCategory() {
        return category;
    }

    public double getBudget() {
        return budget;
    }

    public PendingStandalonePriceMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingStandalonePriceMetricStatus status) {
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

    public boolean canMoveTo(PendingStandalonePriceMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingStandalonePriceMetricStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingStandalonePriceMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingStandalonePriceMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending standalone price metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending standalone price metric", code);
    }

    public double measuredValue() {
        return budget;
    }

    public PendingStandalonePriceMetric copy() {
        return new PendingStandalonePriceMetric(code, title, costCenter, unit, category, budget, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
