package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a driver threshold and its current status. */
public final class DriverThreshold {
    private final String code;
    private final String name;
    private final boolean approved;
    private final double ratio;
    private final int bookingDate;
    private final int windowDays;
    private final List<String> tags;
    private final String counterparty;
    private final boolean pinned;
    private DriverThresholdStatus status;

    public DriverThreshold(
            String code,
            String name,
            boolean approved,
            double ratio,
            int bookingDate,
            int windowDays,
            List<String> tags,
            String counterparty,
            boolean pinned,
            DriverThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.ratio = ratio;
        this.bookingDate = bookingDate;
        this.windowDays = windowDays;
        this.tags = tags;
        this.counterparty = counterparty;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRatio() {
        return ratio;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isPinned() {
        return pinned;
    }

    public DriverThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DriverThresholdStatus status) {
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

    public boolean canMoveTo(DriverThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DriverThresholdStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(DriverThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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
        return Math.round(((double) windowDays + ratio) * 100.0) / 100.0;
    }

    public DriverThreshold copy() {
        return new DriverThreshold(
                code,
                name,
                approved,
                ratio,
                bookingDate,
                windowDays,
                tags,
                counterparty,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
