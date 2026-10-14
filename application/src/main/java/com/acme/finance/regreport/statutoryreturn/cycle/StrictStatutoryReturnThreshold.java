package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a strict statutory return threshold and its current status. */
public final class StrictStatutoryReturnThreshold {
    private String code;
    private final String title;
    private final String summary;
    private String description;
    private final Map<String, String> attributes;
    private final double threshold;
    private final String reviewer;
    private int quantity;
    private final int graceDays;
    private StrictStatutoryReturnThresholdStatus status;

    public StrictStatutoryReturnThreshold(
            String code,
            String title,
            String summary,
            String description,
            Map<String, String> attributes,
            double threshold,
            String reviewer,
            int quantity,
            int graceDays,
            StrictStatutoryReturnThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.description = description;
        this.attributes = attributes;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.quantity = quantity;
        this.graceDays = graceDays;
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

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public StrictStatutoryReturnThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StrictStatutoryReturnThresholdStatus status) {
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

    public boolean canMoveTo(StrictStatutoryReturnThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == StrictStatutoryReturnThresholdStatus.COMPLETED || next == StrictStatutoryReturnThresholdStatus.CANCELLED;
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

    public void moveTo(StrictStatutoryReturnThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict statutory return threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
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

    public double effectiveTotal() {
        return Math.round(((double) quantity - threshold) * 100.0) / 100.0;
    }

    public StrictStatutoryReturnThreshold copy() {
        return new StrictStatutoryReturnThreshold(
                code,
                title,
                summary,
                description,
                attributes,
                threshold,
                reviewer,
                quantity,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
