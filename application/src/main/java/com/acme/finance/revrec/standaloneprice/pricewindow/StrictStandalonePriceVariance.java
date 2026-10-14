package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One strict standalone price variance, with what the planners need to act on it. */
public final class StrictStandalonePriceVariance {
    private final String code;
    private final String name;
    private String ownerId;
    private String notes;
    private final double rate;
    private final List<String> tags;
    private StrictStandalonePriceVarianceStatus status;

    public StrictStandalonePriceVariance(
            String code,
            String name,
            String ownerId,
            String notes,
            double rate,
            List<String> tags,
            StrictStandalonePriceVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.notes = notes;
        this.rate = rate;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public StrictStandalonePriceVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(StrictStandalonePriceVarianceStatus status) {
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

    public boolean canMoveTo(StrictStandalonePriceVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StrictStandalonePriceVarianceStatus.DRAINING || next == StrictStandalonePriceVarianceStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == StrictStandalonePriceVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictStandalonePriceVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict standalone price variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict standalone price variance", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return rate;
    }

    public StrictStandalonePriceVariance copy() {
        return new StrictStandalonePriceVariance(code, name, ownerId, notes, rate, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
