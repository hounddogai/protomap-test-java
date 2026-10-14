package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One weighted billing segment, with what the planners need to act on it. */
public final class WeightedBillingSegment {
    private final String code;
    private final String label;
    private final boolean active;
    private int createdAt;
    private String country;
    private String costCenter;
    private final int bookingDate;
    private double budget;
    private final List<String> tags;
    private int expiresAt;
    private final String summary;
    private WeightedBillingSegmentStatus status;

    public WeightedBillingSegment(
            String code,
            String label,
            boolean active,
            int createdAt,
            String country,
            String costCenter,
            int bookingDate,
            double budget,
            List<String> tags,
            int expiresAt,
            String summary,
            WeightedBillingSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.createdAt = createdAt;
        this.country = country;
        this.costCenter = costCenter;
        this.bookingDate = bookingDate;
        this.budget = budget;
        this.tags = tags;
        this.expiresAt = expiresAt;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSummary() {
        return summary;
    }

    public WeightedBillingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedBillingSegmentStatus status) {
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

    public boolean canMoveTo(WeightedBillingSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedBillingSegmentStatus.ACTIVE;
            }
            case PENDING -> {
                return next == WeightedBillingSegmentStatus.SUSPENDED || next == WeightedBillingSegmentStatus.CLOSED;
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

    public void moveTo(WeightedBillingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted billing segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double adjustedVolume() {
        return Math.round(((double) createdAt + budget) * 100.0) / 100.0;
    }

    public WeightedBillingSegment copy() {
        return new WeightedBillingSegment(
                code,
                label,
                active,
                createdAt,
                country,
                costCenter,
                bookingDate,
                budget,
                tags,
                expiresAt,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
