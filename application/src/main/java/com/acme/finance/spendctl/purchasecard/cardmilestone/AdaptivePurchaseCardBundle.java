package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One adaptive purchase card bundle, with what the planners need to act on it. */
public final class AdaptivePurchaseCardBundle {
    private String code;
    private final String label;
    private final double rate;
    private final int bookingDate;
    private int tenorDays;
    private double score;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private final boolean visible;
    private int version;
    private AdaptivePurchaseCardBundleStatus status;

    public AdaptivePurchaseCardBundle(
            String code,
            String label,
            double rate,
            int bookingDate,
            int tenorDays,
            double score,
            List<String> tags,
            Map<String, String> attributes,
            boolean visible,
            int version,
            AdaptivePurchaseCardBundleStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.tenorDays = tenorDays;
        this.score = score;
        this.tags = tags;
        this.attributes = attributes;
        this.visible = visible;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AdaptivePurchaseCardBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePurchaseCardBundleStatus status) {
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

    public boolean canMoveTo(AdaptivePurchaseCardBundleStatus next) {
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
                return next == AdaptivePurchaseCardBundleStatus.RETIRED;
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

    public void moveTo(AdaptivePurchaseCardBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive purchase card bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double effectiveValue() {
        return Math.round(score * (double) bookingDate * 100.0) / 100.0;
    }

    public AdaptivePurchaseCardBundle copy() {
        return new AdaptivePurchaseCardBundle(
                code,
                label,
                rate,
                bookingDate,
                tenorDays,
                score,
                tags,
                attributes,
                visible,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
