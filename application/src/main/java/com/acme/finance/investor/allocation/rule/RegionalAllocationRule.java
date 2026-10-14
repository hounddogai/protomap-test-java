package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.text.Text;

/** A regional allocation rule as the allocation team keeps it. */
public final class RegionalAllocationRule {
    private final String code;
    private String name;
    private String timezone;
    private String phone;
    private final double exposure;
    private final String country;
    private RegionalAllocationRuleStatus status;

    public RegionalAllocationRule(
            String code,
            String name,
            String timezone,
            String phone,
            double exposure,
            String country,
            RegionalAllocationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.phone = phone;
        this.exposure = exposure;
        this.country = country;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCountry() {
        return country;
    }

    public RegionalAllocationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationRuleStatus status) {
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

    public boolean canMoveTo(RegionalAllocationRuleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RegionalAllocationRuleStatus.ARCHIVED;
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

    public void moveTo(RegionalAllocationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return exposure;
    }

    public RegionalAllocationRule copy() {
        return new RegionalAllocationRule(code, name, timezone, phone, exposure, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
