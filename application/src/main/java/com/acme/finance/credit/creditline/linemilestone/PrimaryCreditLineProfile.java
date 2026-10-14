package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary credit line profile. Its code is unique within a tenant. */
public final class PrimaryCreditLineProfile {
    private final String code;
    private final String name;
    private final int valueDate;
    private final String fiscalPeriod;
    private final String reviewer;
    private final String label;
    private final Map<String, String> attributes;
    private final double floorValue;
    private PrimaryCreditLineProfileStatus status;

    public PrimaryCreditLineProfile(
            String code,
            String name,
            int valueDate,
            String fiscalPeriod,
            String reviewer,
            String label,
            Map<String, String> attributes,
            double floorValue,
            PrimaryCreditLineProfileStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.label = label;
        this.attributes = attributes;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PrimaryCreditLineProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCreditLineProfileStatus status) {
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

    public boolean canMoveTo(PrimaryCreditLineProfileStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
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

    public void moveTo(PrimaryCreditLineProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary credit line profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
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

    public double adjustedTotal() {
        return Math.round(floorValue * (double) valueDate * 100.0) / 100.0;
    }

    public PrimaryCreditLineProfile copy() {
        return new PrimaryCreditLineProfile(
                code,
                name,
                valueDate,
                fiscalPeriod,
                reviewer,
                label,
                attributes,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
