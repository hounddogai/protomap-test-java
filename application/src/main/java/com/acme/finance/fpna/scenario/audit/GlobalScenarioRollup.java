package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;

/** A global scenario rollup as the scenario team keeps it. */
public final class GlobalScenarioRollup {
    private final String code;
    private final String name;
    private final double interestRate;
    private final double weight;
    private String unit;
    private final int sequence;
    private String phone;
    private final double margin;
    private final String description;
    private GlobalScenarioRollupStatus status;

    public GlobalScenarioRollup(
            String code,
            String name,
            double interestRate,
            double weight,
            String unit,
            int sequence,
            String phone,
            double margin,
            String description,
            GlobalScenarioRollupStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.weight = weight;
        this.unit = unit;
        this.sequence = sequence;
        this.phone = phone;
        this.margin = margin;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getSequence() {
        return sequence;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getMargin() {
        return margin;
    }

    public String getDescription() {
        return description;
    }

    public GlobalScenarioRollupStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalScenarioRollupStatus status) {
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

    public boolean canMoveTo(GlobalScenarioRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(GlobalScenarioRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global scenario rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round(margin * weight * 100.0) / 100.0;
    }

    public GlobalScenarioRollup copy() {
        return new GlobalScenarioRollup(
                code,
                name,
                interestRate,
                weight,
                unit,
                sequence,
                phone,
                margin,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
