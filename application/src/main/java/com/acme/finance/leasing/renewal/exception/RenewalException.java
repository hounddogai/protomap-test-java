package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One renewal exception, with what the planners need to act on it. */
public final class RenewalException {
    private String code;
    private String title;
    private final String name;
    private final int priority;
    private final List<String> tags;
    private final double ceiling;
    private RenewalExceptionStatus status;

    public RenewalException(
            String code,
            String title,
            String name,
            int priority,
            List<String> tags,
            double ceiling,
            RenewalExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.priority = priority;
        this.tags = tags;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RenewalExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalExceptionStatus status) {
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

    public boolean canMoveTo(RenewalExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RenewalExceptionStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RenewalExceptionStatus.DRAINING || next == RenewalExceptionStatus.STOPPED;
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

    public void moveTo(RenewalExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(((double) priority + ceiling) * 100.0) / 100.0;
    }

    public RenewalException copy() {
        return new RenewalException(code, title, name, priority, tags, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
