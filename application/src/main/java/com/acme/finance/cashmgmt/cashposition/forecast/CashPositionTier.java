package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One cash position tier, with what the planners need to act on it. */
public final class CashPositionTier {
    private String code;
    private String name;
    private final int attempts;
    private String title;
    private final List<String> tags;
    private int valueDate;
    private CashPositionTierStatus status;

    public CashPositionTier(
            String code,
            String name,
            int attempts,
            String title,
            List<String> tags,
            int valueDate,
            CashPositionTierStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.title = title;
        this.tags = tags;
        this.valueDate = valueDate;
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

    public int getAttempts() {
        return attempts;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public CashPositionTierStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionTierStatus status) {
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

    public boolean canMoveTo(CashPositionTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CashPositionTierStatus.STOPPED;
            }
            case READY -> {
                return next == CashPositionTierStatus.DRAINING;
            }
            case DRAINING -> {
                return next == CashPositionTierStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round(((double) valueDate - (double) attempts) * 100.0) / 100.0;
    }

    public CashPositionTier copy() {
        return new CashPositionTier(code, name, attempts, title, tags, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
