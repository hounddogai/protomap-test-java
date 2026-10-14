package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a rating entry and its current status. */
public final class RatingEntry {
    private final String code;
    private String title;
    private final double floorValue;
    private double fxRate;
    private final Map<String, String> attributes;
    private int sequence;
    private double maximum;
    private RatingEntryStatus status;

    public RatingEntry(
            String code,
            String title,
            double floorValue,
            double fxRate,
            Map<String, String> attributes,
            int sequence,
            double maximum,
            RatingEntryStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.sequence = sequence;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public RatingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RatingEntryStatus status) {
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

    public boolean canMoveTo(RatingEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RatingEntryStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RatingEntryStatus.EXPIRED;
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

    public void moveTo(RatingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double effectiveExposure() {
        return Math.round((maximum + (double) sequence) * 100.0) / 100.0;
    }

    public RatingEntry copy() {
        return new RatingEntry(code, title, floorValue, fxRate, attributes, sequence, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
