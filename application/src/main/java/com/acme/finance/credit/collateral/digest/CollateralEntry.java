package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;

/** One collateral entry, with what the planners need to act on it. */
public final class CollateralEntry {
    private String code;
    private String name;
    private final double threshold;
    private final double minimum;
    private final boolean pinned;
    private final int valueDate;
    private final boolean active;
    private final String contactEmail;
    private final String source;
    private CollateralEntryStatus status;

    public CollateralEntry(
            String code,
            String name,
            double threshold,
            double minimum,
            boolean pinned,
            int valueDate,
            boolean active,
            String contactEmail,
            String source,
            CollateralEntryStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.minimum = minimum;
        this.pinned = pinned;
        this.valueDate = valueDate;
        this.active = active;
        this.contactEmail = contactEmail;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSource() {
        return source;
    }

    public CollateralEntryStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CollateralEntryStatus.REJECTED;
            }
            case REJECTED -> {
                return next == CollateralEntryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CollateralEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((threshold - minimum) * 100.0) / 100.0;
    }

    public CollateralEntry copy() {
        return new CollateralEntry(
                code,
                name,
                threshold,
                minimum,
                pinned,
                valueDate,
                active,
                contactEmail,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
