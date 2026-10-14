package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;

/** One weighted template digest, with what the planners need to act on it. */
public final class WeightedTemplateDigest {
    private String code;
    private String title;
    private final int sequence;
    private final double minimum;
    private final double floorValue;
    private double weight;
    private final double taxRate;
    private final String timezone;
    private final boolean visible;
    private final int limit;
    private int createdAt;
    private WeightedTemplateDigestStatus status;

    public WeightedTemplateDigest(
            String code,
            String title,
            int sequence,
            double minimum,
            double floorValue,
            double weight,
            double taxRate,
            String timezone,
            boolean visible,
            int limit,
            int createdAt,
            WeightedTemplateDigestStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.minimum = minimum;
        this.floorValue = floorValue;
        this.weight = weight;
        this.taxRate = taxRate;
        this.timezone = timezone;
        this.visible = visible;
        this.limit = limit;
        this.createdAt = createdAt;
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

    public int getSequence() {
        return sequence;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getLimit() {
        return limit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public WeightedTemplateDigestStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedTemplateDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedTemplateDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedTemplateDigestStatus.RESOLVED || next == WeightedTemplateDigestStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == WeightedTemplateDigestStatus.RESOLVED || next == WeightedTemplateDigestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == WeightedTemplateDigestStatus.REOPENED || next == WeightedTemplateDigestStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedTemplateDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted template digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((floorValue + (double) limit) * 100.0) / 100.0;
    }

    public WeightedTemplateDigest copy() {
        return new WeightedTemplateDigest(
                code,
                title,
                sequence,
                minimum,
                floorValue,
                weight,
                taxRate,
                timezone,
                visible,
                limit,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
