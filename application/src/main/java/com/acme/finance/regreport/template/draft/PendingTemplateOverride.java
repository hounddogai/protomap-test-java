package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;

/** A pending template override as the template team keeps it. */
public final class PendingTemplateOverride {
    private String code;
    private String title;
    private final int attempts;
    private final boolean visible;
    private final double ceiling;
    private PendingTemplateOverrideStatus status;

    public PendingTemplateOverride(
            String code,
            String title,
            int attempts,
            boolean visible,
            double ceiling,
            PendingTemplateOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.visible = visible;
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

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PendingTemplateOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTemplateOverrideStatus status) {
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

    public boolean canMoveTo(PendingTemplateOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PendingTemplateOverrideStatus.PUBLISHED;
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

    public void moveTo(PendingTemplateOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending template override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round(ceiling * (double) attempts * 100.0) / 100.0;
    }

    public PendingTemplateOverride copy() {
        return new PendingTemplateOverride(code, title, attempts, visible, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
