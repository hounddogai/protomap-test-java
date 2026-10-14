package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a manual vendor spend threshold and its current status. */
public final class ManualVendorSpendThreshold {
    private String code;
    private String name;
    private String ownerId;
    private final int valueDate;
    private double minimum;
    private String costCenter;
    private final String region;
    private final Map<String, String> attributes;
    private ManualVendorSpendThresholdStatus status;

    public ManualVendorSpendThreshold(
            String code,
            String name,
            String ownerId,
            int valueDate,
            double minimum,
            String costCenter,
            String region,
            Map<String, String> attributes,
            ManualVendorSpendThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.valueDate = valueDate;
        this.minimum = minimum;
        this.costCenter = costCenter;
        this.region = region;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getRegion() {
        return region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ManualVendorSpendThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ManualVendorSpendThresholdStatus status) {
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

    public boolean canMoveTo(ManualVendorSpendThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ManualVendorSpendThresholdStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualVendorSpendThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual vendor spend threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double adjustedValue() {
        return Math.round(((double) valueDate - minimum) * 100.0) / 100.0;
    }

    public ManualVendorSpendThreshold copy() {
        return new ManualVendorSpendThreshold(
                code,
                name,
                ownerId,
                valueDate,
                minimum,
                costCenter,
                region,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
