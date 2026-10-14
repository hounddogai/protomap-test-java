package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a default template estimate and its current status. */
public final class DefaultTemplateEstimate {
    private String code;
    private final String name;
    private final boolean pinned;
    private int sequence;
    private final double threshold;
    private final Map<String, String> attributes;
    private final int retries;
    private final double minimum;
    private final double principal;
    private final int capacity;
    private DefaultTemplateEstimateStatus status;

    public DefaultTemplateEstimate(
            String code,
            String name,
            boolean pinned,
            int sequence,
            double threshold,
            Map<String, String> attributes,
            int retries,
            double minimum,
            double principal,
            int capacity,
            DefaultTemplateEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.sequence = sequence;
        this.threshold = threshold;
        this.attributes = attributes;
        this.retries = retries;
        this.minimum = minimum;
        this.principal = principal;
        this.capacity = capacity;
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

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getThreshold() {
        return threshold;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRetries() {
        return retries;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCapacity() {
        return capacity;
    }

    public DefaultTemplateEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTemplateEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultTemplateEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultTemplateEstimateStatus.SUSPENDED || next == DefaultTemplateEstimateStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultTemplateEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default template estimate %s cannot move from %s to %s", code, status, next));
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

    public double weightedExposure() {
        return Math.round(((double) retries - minimum) * 100.0) / 100.0;
    }

    public DefaultTemplateEstimate copy() {
        return new DefaultTemplateEstimate(
                code,
                name,
                pinned,
                sequence,
                threshold,
                attributes,
                retries,
                minimum,
                principal,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
