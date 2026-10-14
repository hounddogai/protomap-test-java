package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;

/** One seasonal tax return template, with what the planners need to act on it. */
public final class SeasonalTaxReturnTemplate {
    private String code;
    private final String title;
    private String region;
    private double floorValue;
    private String externalRef;
    private SeasonalTaxReturnTemplateStatus status;

    public SeasonalTaxReturnTemplate(
            String code,
            String title,
            String region,
            double floorValue,
            String externalRef,
            SeasonalTaxReturnTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.floorValue = floorValue;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public SeasonalTaxReturnTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalTaxReturnTemplateStatus status) {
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

    public boolean canMoveTo(SeasonalTaxReturnTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalTaxReturnTemplateStatus.APPROVED || next == SeasonalTaxReturnTemplateStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(SeasonalTaxReturnTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal tax return template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return floorValue;
    }

    public SeasonalTaxReturnTemplate copy() {
        return new SeasonalTaxReturnTemplate(code, title, region, floorValue, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
