package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;

/** The record of a default tax lot mapping and its current status. */
public final class DefaultTaxLotMapping {
    private String code;
    private final String name;
    private double budget;
    private double rate;
    private final double ratio;
    private final double margin;
    private final boolean active;
    private final boolean archived;
    private final double ceiling;
    private DefaultTaxLotMappingStatus status;

    public DefaultTaxLotMapping(
            String code,
            String name,
            double budget,
            double rate,
            double ratio,
            double margin,
            boolean active,
            boolean archived,
            double ceiling,
            DefaultTaxLotMappingStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.rate = rate;
        this.ratio = ratio;
        this.margin = margin;
        this.active = active;
        this.archived = archived;
        this.ceiling = ceiling;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCeiling() {
        return ceiling;
    }

    public DefaultTaxLotMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxLotMappingStatus status) {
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

    public boolean canMoveTo(DefaultTaxLotMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == DefaultTaxLotMappingStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTaxLotMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax lot mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedTotal() {
        return Math.round((ratio - ceiling) * 100.0) / 100.0;
    }

    public DefaultTaxLotMapping copy() {
        return new DefaultTaxLotMapping(code, name, budget, rate, ratio, margin, active, archived, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
