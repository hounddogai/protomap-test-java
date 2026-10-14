package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a standalone price summary and its current status. */
public final class StandalonePriceSummary {
    private String code;
    private String name;
    private final int windowDays;
    private final List<String> tags;
    private int updatedAt;
    private StandalonePriceSummaryStatus status;

    public StandalonePriceSummary(
            String code,
            String name,
            int windowDays,
            List<String> tags,
            int updatedAt,
            StandalonePriceSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.tags = tags;
        this.updatedAt = updatedAt;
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

    public int getWindowDays() {
        return windowDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public StandalonePriceSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceSummaryStatus status) {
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

    public boolean canMoveTo(StandalonePriceSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StandalonePriceSummaryStatus.REJECTED || next == StandalonePriceSummaryStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StandalonePriceSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "standalone price summary", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round((double) windowDays * (double) updatedAt * 100.0) / 100.0;
    }

    public StandalonePriceSummary copy() {
        return new StandalonePriceSummary(code, name, windowDays, tags, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
