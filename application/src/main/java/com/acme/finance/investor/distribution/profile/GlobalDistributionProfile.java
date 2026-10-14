package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A global distribution profile. Its code is unique within a tenant. */
public final class GlobalDistributionProfile {
    private String code;
    private String title;
    private final int graceDays;
    private String label;
    private final Map<String, String> attributes;
    private GlobalDistributionProfileStatus status;

    public GlobalDistributionProfile(
            String code,
            String title,
            int graceDays,
            String label,
            Map<String, String> attributes,
            GlobalDistributionProfileStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.label = label;
        this.attributes = attributes;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public GlobalDistributionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDistributionProfileStatus status) {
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

    public boolean canMoveTo(GlobalDistributionProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalDistributionProfileStatus.PUBLISHED || next == GlobalDistributionProfileStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == GlobalDistributionProfileStatus.PUBLISHED || next == GlobalDistributionProfileStatus.RETIRED;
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

    public void moveTo(GlobalDistributionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global distribution profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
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

    public double measuredValue() {
        return (double) graceDays;
    }

    public GlobalDistributionProfile copy() {
        return new GlobalDistributionProfile(code, title, graceDays, label, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
