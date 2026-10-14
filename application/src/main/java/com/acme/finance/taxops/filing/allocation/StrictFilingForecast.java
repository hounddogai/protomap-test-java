package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A strict filing forecast as the filing team keeps it. */
public final class StrictFilingForecast {
    private String code;
    private final String label;
    private final String category;
    private final double minimum;
    private final double discount;
    private int sequence;
    private int createdAt;
    private final double score;
    private final double fxRate;
    private final int endsAt;
    private final Map<String, String> attributes;
    private StrictFilingForecastStatus status;

    public StrictFilingForecast(
            String code,
            String label,
            String category,
            double minimum,
            double discount,
            int sequence,
            int createdAt,
            double score,
            double fxRate,
            int endsAt,
            Map<String, String> attributes,
            StrictFilingForecastStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.minimum = minimum;
        this.discount = discount;
        this.sequence = sequence;
        this.createdAt = createdAt;
        this.score = score;
        this.fxRate = fxRate;
        this.endsAt = endsAt;
        this.attributes = attributes;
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

    public String getCategory() {
        return category;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getDiscount() {
        return discount;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public StrictFilingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictFilingForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictFilingForecastStatus.READY || next == StrictFilingForecastStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StrictFilingForecastStatus.DRAINING || next == StrictFilingForecastStatus.STOPPED;
            }
            case DRAINING -> {
                return next == StrictFilingForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictFilingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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
        return Math.round((fxRate - (double) sequence) * 100.0) / 100.0;
    }

    public StrictFilingForecast copy() {
        return new StrictFilingForecast(
                code,
                label,
                category,
                minimum,
                discount,
                sequence,
                createdAt,
                score,
                fxRate,
                endsAt,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
