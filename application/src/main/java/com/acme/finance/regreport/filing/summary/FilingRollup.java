package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.text.Text;

/** One filing rollup, with what the planners need to act on it. */
public final class FilingRollup {
    private String code;
    private String label;
    private String title;
    private final boolean visible;
    private int endsAt;
    private FilingRollupStatus status;

    public FilingRollup(
            String code,
            String label,
            String title,
            boolean visible,
            int endsAt,
            FilingRollupStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.visible = visible;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public FilingRollupStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FilingRollupStatus.RESOLVED || next == FilingRollupStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == FilingRollupStatus.REOPENED || next == FilingRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public FilingRollup copy() {
        return new FilingRollup(code, label, title, visible, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
