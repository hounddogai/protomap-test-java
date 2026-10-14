package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a fund template and its current status. */
public final class FundTemplate {
    private final String code;
    private final String name;
    private final String country;
    private final double ceiling;
    private final boolean visible;
    private FundTemplateStatus status;

    public FundTemplate(
            String code,
            String name,
            String country,
            double ceiling,
            boolean visible,
            FundTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.ceiling = ceiling;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isVisible() {
        return visible;
    }

    public FundTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(FundTemplateStatus status) {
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

    public boolean canMoveTo(FundTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FundTemplateStatus.PUBLISHED || next == FundTemplateStatus.RETIRED;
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

    public void moveTo(FundTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public FundTemplate copy() {
        return new FundTemplate(code, name, country, ceiling, visible, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
