package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A distribution allocation as the distribution team keeps it. */
public final class DistributionAllocation {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final double threshold;
    private final String description;
    private int startsAt;
    private DistributionAllocationStatus status;

    public DistributionAllocation(
            String code,
            String title,
            Map<String, String> attributes,
            double threshold,
            String description,
            int startsAt,
            DistributionAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.threshold = threshold;
        this.description = description;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public DistributionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionAllocationStatus status) {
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

    public boolean canMoveTo(DistributionAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == DistributionAllocationStatus.DONE;
            }
            case QUEUED -> {
                return next == DistributionAllocationStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DistributionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double adjustedExposure() {
        return Math.round((threshold - (double) startsAt) * 100.0) / 100.0;
    }

    public DistributionAllocation copy() {
        return new DistributionAllocation(code, title, attributes, threshold, description, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
