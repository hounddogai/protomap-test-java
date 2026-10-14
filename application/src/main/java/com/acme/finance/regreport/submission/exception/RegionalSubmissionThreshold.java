package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One regional submission threshold, with what the planners need to act on it. */
public final class RegionalSubmissionThreshold {
    private final String code;
    private final String title;
    private final int valueDate;
    private final double taxRate;
    private final Map<String, String> attributes;
    private final int durationMinutes;
    private final int bookingDate;
    private final double discount;
    private final List<String> tags;
    private final double exposure;
    private String reviewer;
    private RegionalSubmissionThresholdStatus status;

    public RegionalSubmissionThreshold(
            String code,
            String title,
            int valueDate,
            double taxRate,
            Map<String, String> attributes,
            int durationMinutes,
            int bookingDate,
            double discount,
            List<String> tags,
            double exposure,
            String reviewer,
            RegionalSubmissionThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.attributes = attributes;
        this.durationMinutes = durationMinutes;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.tags = tags;
        this.exposure = exposure;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getExposure() {
        return exposure;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public RegionalSubmissionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalSubmissionThresholdStatus status) {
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

    public boolean canMoveTo(RegionalSubmissionThresholdStatus next) {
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
                return next == RegionalSubmissionThresholdStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == RegionalSubmissionThresholdStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalSubmissionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional submission threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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
        return Math.round((double) valueDate * discount * 100.0) / 100.0;
    }

    public RegionalSubmissionThreshold copy() {
        return new RegionalSubmissionThreshold(
                code,
                title,
                valueDate,
                taxRate,
                attributes,
                durationMinutes,
                bookingDate,
                discount,
                tags,
                exposure,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
