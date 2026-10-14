package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One adaptive period close window, with what the planners need to act on it. */
public final class AdaptivePeriodCloseWindow {
    private final String code;
    private final String title;
    private final boolean archived;
    private final int priority;
    private final double cost;
    private final String segment;
    private final String region;
    private final String glAccount;
    private final String costCenter;
    private final Map<String, String> attributes;
    private final boolean visible;
    private AdaptivePeriodCloseWindowStatus status;

    public AdaptivePeriodCloseWindow(
            String code,
            String title,
            boolean archived,
            int priority,
            double cost,
            String segment,
            String region,
            String glAccount,
            String costCenter,
            Map<String, String> attributes,
            boolean visible,
            AdaptivePeriodCloseWindowStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.priority = priority;
        this.cost = cost;
        this.segment = segment;
        this.region = region;
        this.glAccount = glAccount;
        this.costCenter = costCenter;
        this.attributes = attributes;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public String getRegion() {
        return region;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isVisible() {
        return visible;
    }

    public AdaptivePeriodCloseWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePeriodCloseWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptivePeriodCloseWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePeriodCloseWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive period close window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "adaptive period close window", code);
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

    public double effectiveLoad() {
        return Math.round((cost + (double) priority) * 100.0) / 100.0;
    }

    public AdaptivePeriodCloseWindow copy() {
        return new AdaptivePeriodCloseWindow(
                code,
                title,
                archived,
                priority,
                cost,
                segment,
                region,
                glAccount,
                costCenter,
                attributes,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
