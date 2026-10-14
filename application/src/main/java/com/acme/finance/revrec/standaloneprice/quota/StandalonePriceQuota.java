package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.text.Text;

/** A standalone price quota as the standalone price team keeps it. */
public final class StandalonePriceQuota {
    private String code;
    private final String label;
    private String category;
    private int durationMinutes;
    private final double weight;
    private StandalonePriceQuotaStatus status;

    public StandalonePriceQuota(
            String code,
            String label,
            String category,
            int durationMinutes,
            double weight,
            StandalonePriceQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.weight = weight;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getWeight() {
        return weight;
    }

    public StandalonePriceQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceQuotaStatus status) {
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

    public boolean canMoveTo(StandalonePriceQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes - weight) * 100.0) / 100.0;
    }

    public StandalonePriceQuota copy() {
        return new StandalonePriceQuota(code, label, category, durationMinutes, weight, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
