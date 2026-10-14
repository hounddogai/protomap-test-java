package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a schedule tier and its current status. */
public final class ScheduleTier {
    private String code;
    private final String name;
    private double margin;
    private final double rate;
    private final double taxRate;
    private String costCenter;
    private double minimum;
    private final double cost;
    private final String entityCode;
    private final int graceDays;
    private final Map<String, String> attributes;
    private ScheduleTierStatus status;

    public ScheduleTier(
            String code,
            String name,
            double margin,
            double rate,
            double taxRate,
            String costCenter,
            double minimum,
            double cost,
            String entityCode,
            int graceDays,
            Map<String, String> attributes,
            ScheduleTierStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.rate = rate;
        this.taxRate = taxRate;
        this.costCenter = costCenter;
        this.minimum = minimum;
        this.cost = cost;
        this.entityCode = entityCode;
        this.graceDays = graceDays;
        this.attributes = attributes;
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

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getRate() {
        return rate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCost() {
        return cost;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ScheduleTierStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleTierStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedVolume() {
        return Math.round((margin + taxRate) * 100.0) / 100.0;
    }

    public ScheduleTier copy() {
        return new ScheduleTier(
                code,
                name,
                margin,
                rate,
                taxRate,
                costCenter,
                minimum,
                cost,
                entityCode,
                graceDays,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
