package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;

/** A right of use rule. Its code is unique within a tenant. */
public final class RightOfUseRule {
    private String code;
    private final String label;
    private int graceDays;
    private String unit;
    private final String country;
    private final boolean active;
    private RightOfUseRuleStatus status;

    public RightOfUseRule(
            String code,
            String label,
            int graceDays,
            String unit,
            String country,
            boolean active,
            RightOfUseRuleStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.unit = unit;
        this.country = country;
        this.active = active;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public boolean isActive() {
        return active;
    }

    public RightOfUseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseRuleStatus status) {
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

    public boolean canMoveTo(RightOfUseRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RightOfUseRuleStatus.PUBLISHED;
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
                return next == RightOfUseRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "right of use rule", code);
    }

    public double measuredValue() {
        return (double) graceDays;
    }

    public RightOfUseRule copy() {
        return new RightOfUseRule(code, label, graceDays, unit, country, active, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
