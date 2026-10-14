package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a filing window and its current status. */
public final class FilingWindow {
    private final String code;
    private final String label;
    private final double interestRate;
    private final String name;
    private final String title;
    private final String fiscalPeriod;
    private final Map<String, String> attributes;
    private final String ownerId;
    private int endsAt;
    private final double rate;
    private final double floorValue;
    private FilingWindowStatus status;

    public FilingWindow(
            String code,
            String label,
            double interestRate,
            String name,
            String title,
            String fiscalPeriod,
            Map<String, String> attributes,
            String ownerId,
            int endsAt,
            double rate,
            double floorValue,
            FilingWindowStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.name = name;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.ownerId = ownerId;
        this.endsAt = endsAt;
        this.rate = rate;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRate() {
        return rate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public FilingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(FilingWindowStatus status) {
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

    public boolean canMoveTo(FilingWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FilingWindowStatus.READY;
            }
            case READY -> {
                return next == FilingWindowStatus.DRAINING || next == FilingWindowStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "filing window", code);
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

    public double weightedVolume() {
        return Math.round((floorValue - interestRate) * 100.0) / 100.0;
    }

    public FilingWindow copy() {
        return new FilingWindow(
                code,
                label,
                interestRate,
                name,
                title,
                fiscalPeriod,
                attributes,
                ownerId,
                endsAt,
                rate,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
