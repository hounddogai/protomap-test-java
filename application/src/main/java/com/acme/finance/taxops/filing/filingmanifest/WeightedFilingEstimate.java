package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a weighted filing estimate and its current status. */
public final class WeightedFilingEstimate {
    private String code;
    private final String title;
    private final int attempts;
    private int updatedAt;
    private final boolean active;
    private final String segment;
    private final double maximum;
    private final double weight;
    private final List<String> tags;
    private final boolean visible;
    private final String country;
    private WeightedFilingEstimateStatus status;

    public WeightedFilingEstimate(
            String code,
            String title,
            int attempts,
            int updatedAt,
            boolean active,
            String segment,
            double maximum,
            double weight,
            List<String> tags,
            boolean visible,
            String country,
            WeightedFilingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.active = active;
        this.segment = segment;
        this.maximum = maximum;
        this.weight = weight;
        this.tags = tags;
        this.visible = visible;
        this.country = country;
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

    public int getAttempts() {
        return attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getSegment() {
        return segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public WeightedFilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFilingEstimateStatus status) {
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

    public boolean canMoveTo(WeightedFilingEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedFilingEstimateStatus.SUSPENDED || next == WeightedFilingEstimateStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WeightedFilingEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedFilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double weightedTotal() {
        return Math.round((double) updatedAt * maximum * 100.0) / 100.0;
    }

    public WeightedFilingEstimate copy() {
        return new WeightedFilingEstimate(
                code,
                title,
                attempts,
                updatedAt,
                active,
                segment,
                maximum,
                weight,
                tags,
                visible,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
