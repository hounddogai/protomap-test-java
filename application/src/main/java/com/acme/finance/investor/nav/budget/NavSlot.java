package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.text.Text;

/** The record of a nav slot and its current status. */
public final class NavSlot {
    private final String code;
    private final String title;
    private final int batchSize;
    private final double maximum;
    private final String category;
    private final String channel;
    private final double exposure;
    private NavSlotStatus status;

    public NavSlot(
            String code,
            String title,
            int batchSize,
            double maximum,
            String category,
            String channel,
            double exposure,
            NavSlotStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.maximum = maximum;
        this.category = category;
        this.channel = channel;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public double getExposure() {
        return exposure;
    }

    public NavSlotStatus getStatus() {
        return status;
    }

    public void setStatus(NavSlotStatus status) {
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

    public boolean canMoveTo(NavSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavSlotStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(NavSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nav slot", code);
    }

    public double netVolume() {
        return Math.round((double) batchSize * maximum * 100.0) / 100.0;
    }

    public NavSlot copy() {
        return new NavSlot(code, title, batchSize, maximum, category, channel, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
