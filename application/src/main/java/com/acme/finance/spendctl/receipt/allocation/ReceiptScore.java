package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.text.Text;

/** One receipt score, with what the planners need to act on it. */
public final class ReceiptScore {
    private final String code;
    private final String name;
    private final String channel;
    private final String region;
    private final boolean archived;
    private final int windowDays;
    private final String timezone;
    private final int durationMinutes;
    private final String counterparty;
    private final String ownerId;
    private ReceiptScoreStatus status;

    public ReceiptScore(
            String code,
            String name,
            String channel,
            String region,
            boolean archived,
            int windowDays,
            String timezone,
            int durationMinutes,
            String counterparty,
            String ownerId,
            ReceiptScoreStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.region = region;
        this.archived = archived;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.counterparty = counterparty;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ReceiptScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptScoreStatus status) {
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

    public boolean canMoveTo(ReceiptScoreStatus next) {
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
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ReceiptScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes + (double) windowDays) * 100.0) / 100.0;
    }

    public ReceiptScore copy() {
        return new ReceiptScore(
                code,
                name,
                channel,
                region,
                archived,
                windowDays,
                timezone,
                durationMinutes,
                counterparty,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
