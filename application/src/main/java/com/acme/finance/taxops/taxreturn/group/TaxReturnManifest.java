package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;

/** One tax return manifest, with what the planners need to act on it. */
public final class TaxReturnManifest {
    private final String code;
    private String name;
    private double budget;
    private final boolean visible;
    private final int graceDays;
    private String category;
    private final int valueDate;
    private String unit;
    private final String region;
    private final double threshold;
    private final double interestRate;
    private TaxReturnManifestStatus status;

    public TaxReturnManifest(
            String code,
            String name,
            double budget,
            boolean visible,
            int graceDays,
            String category,
            int valueDate,
            String unit,
            String region,
            double threshold,
            double interestRate,
            TaxReturnManifestStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.visible = visible;
        this.graceDays = graceDays;
        this.category = category;
        this.valueDate = valueDate;
        this.unit = unit;
        this.region = region;
        this.threshold = threshold;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isVisible() {
        return visible;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getRegion() {
        return region;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public TaxReturnManifestStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TaxReturnManifestStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == TaxReturnManifestStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax return manifest", code);
    }

    public double adjustedLoad() {
        return Math.round((double) graceDays * (double) valueDate * 100.0) / 100.0;
    }

    public TaxReturnManifest copy() {
        return new TaxReturnManifest(
                code,
                name,
                budget,
                visible,
                graceDays,
                category,
                valueDate,
                unit,
                region,
                threshold,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
