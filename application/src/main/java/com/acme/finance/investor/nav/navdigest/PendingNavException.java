package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending nav exception as the nav team keeps it. */
public final class PendingNavException {
    private final String code;
    private String title;
    private int graceDays;
    private String reviewer;
    private final Map<String, String> attributes;
    private PendingNavExceptionStatus status;

    public PendingNavException(
            String code,
            String title,
            int graceDays,
            String reviewer,
            Map<String, String> attributes,
            PendingNavExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.reviewer = reviewer;
        this.attributes = attributes;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PendingNavExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNavExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingNavExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PendingNavExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingNavExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nav exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double measuredValue() {
        return (double) graceDays;
    }

    public PendingNavException copy() {
        return new PendingNavException(code, title, graceDays, reviewer, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
