package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a journal rollup and its current status. */
public final class JournalRollup {
    private final String code;
    private final String title;
    private final double interestRate;
    private int updatedAt;
    private final int expiresAt;
    private final Map<String, String> attributes;
    private final String region;
    private final String timezone;
    private final double discount;
    private final String segment;
    private JournalRollupStatus status;

    public JournalRollup(
            String code,
            String title,
            double interestRate,
            int updatedAt,
            int expiresAt,
            Map<String, String> attributes,
            String region,
            String timezone,
            double discount,
            String segment,
            JournalRollupStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.attributes = attributes;
        this.region = region;
        this.timezone = timezone;
        this.discount = discount;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getRegion() {
        return region;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public JournalRollupStatus getStatus() {
        return status;
    }

    public void setStatus(JournalRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == JournalRollupStatus.DONE || next == JournalRollupStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double weightedTotal() {
        return Math.round((double) expiresAt * interestRate * 100.0) / 100.0;
    }

    public JournalRollup copy() {
        return new JournalRollup(
                code,
                title,
                interestRate,
                updatedAt,
                expiresAt,
                attributes,
                region,
                timezone,
                discount,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
