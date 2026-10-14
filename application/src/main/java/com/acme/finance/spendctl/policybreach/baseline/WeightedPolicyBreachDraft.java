package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A weighted policy breach draft as the policy breach team keeps it. */
public final class WeightedPolicyBreachDraft {
    private String code;
    private String name;
    private final String summary;
    private String segment;
    private final String source;
    private int createdAt;
    private final double exposure;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private WeightedPolicyBreachDraftStatus status;

    public WeightedPolicyBreachDraft(
            String code,
            String name,
            String summary,
            String segment,
            String source,
            int createdAt,
            double exposure,
            int bookingDate,
            Map<String, String> attributes,
            WeightedPolicyBreachDraftStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.segment = segment;
        this.source = source;
        this.createdAt = createdAt;
        this.exposure = exposure;
        this.bookingDate = bookingDate;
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

    public String getSummary() {
        return summary;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getExposure() {
        return exposure;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public WeightedPolicyBreachDraftStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPolicyBreachDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedPolicyBreachDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedPolicyBreachDraftStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == WeightedPolicyBreachDraftStatus.IN_PROGRESS || next == WeightedPolicyBreachDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPolicyBreachDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted policy breach draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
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

    public double projectedTotal() {
        return Math.round(((double) bookingDate - exposure) * 100.0) / 100.0;
    }

    public WeightedPolicyBreachDraft copy() {
        return new WeightedPolicyBreachDraft(
                code,
                name,
                summary,
                segment,
                source,
                createdAt,
                exposure,
                bookingDate,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
