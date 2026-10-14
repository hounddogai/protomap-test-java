package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One vendor spend mapping, with what the planners need to act on it. */
public final class VendorSpendMapping {
    private final String code;
    private String name;
    private final Map<String, String> attributes;
    private final int priority;
    private final String glAccount;
    private final double exposure;
    private int createdAt;
    private final int sequence;
    private String label;
    private final double taxRate;
    private VendorSpendMappingStatus status;

    public VendorSpendMapping(
            String code,
            String name,
            Map<String, String> attributes,
            int priority,
            String glAccount,
            double exposure,
            int createdAt,
            int sequence,
            String label,
            double taxRate,
            VendorSpendMappingStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.priority = priority;
        this.glAccount = glAccount;
        this.exposure = exposure;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.label = label;
        this.taxRate = taxRate;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getPriority() {
        return priority;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public VendorSpendMappingStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendMappingStatus next) {
        switch (status) {
            case NEW -> {
                return next == VendorSpendMappingStatus.RUNNING;
            }
            case QUEUED -> {
                return next == VendorSpendMappingStatus.RUNNING || next == VendorSpendMappingStatus.FAILED;
            }
            case RUNNING -> {
                return next == VendorSpendMappingStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend mapping", code);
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

    public double weightedVolume() {
        return Math.round((exposure + (double) priority) * 100.0) / 100.0;
    }

    public VendorSpendMapping copy() {
        return new VendorSpendMapping(
                code,
                name,
                attributes,
                priority,
                glAccount,
                exposure,
                createdAt,
                sequence,
                label,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
