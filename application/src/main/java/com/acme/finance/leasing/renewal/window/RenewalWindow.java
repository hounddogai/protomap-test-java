package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A renewal window. Its code is unique within a tenant. */
public final class RenewalWindow {
    private final String code;
    private final String name;
    private final int limit;
    private final double rate;
    private final List<String> tags;
    private RenewalWindowStatus status;

    public RenewalWindow(
            String code,
            String name,
            int limit,
            double rate,
            List<String> tags,
            RenewalWindowStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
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

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public RenewalWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalWindowStatus status) {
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

    public boolean canMoveTo(RenewalWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RenewalWindowStatus.STOPPED;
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

    public void moveTo(RenewalWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal window %s cannot move from %s to %s", code, status, next));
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

    public double netVolume() {
        return Math.round((rate - (double) limit) * 100.0) / 100.0;
    }

    public RenewalWindow copy() {
        return new RenewalWindow(code, name, limit, rate, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
