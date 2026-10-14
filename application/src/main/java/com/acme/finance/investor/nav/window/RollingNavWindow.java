package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling nav window. Its code is unique within a tenant. */
public final class RollingNavWindow {
    private final String code;
    private String title;
    private final int retries;
    private final List<String> tags;
    private final boolean active;
    private final int valueDate;
    private String ledgerCode;
    private RollingNavWindowStatus status;

    public RollingNavWindow(
            String code,
            String title,
            int retries,
            List<String> tags,
            boolean active,
            int valueDate,
            String ledgerCode,
            RollingNavWindowStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.tags = tags;
        this.active = active;
        this.valueDate = valueDate;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isActive() {
        return active;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public RollingNavWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNavWindowStatus status) {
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

    public boolean canMoveTo(RollingNavWindowStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RollingNavWindowStatus.PUBLISHED;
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

    public void moveTo(RollingNavWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nav window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round(((double) valueDate - (double) retries) * 100.0) / 100.0;
    }

    public RollingNavWindow copy() {
        return new RollingNavWindow(code, title, retries, tags, active, valueDate, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
