package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;

/** A primary template score as the template team keeps it. */
public final class PrimaryTemplateScore {
    private final String code;
    private final String title;
    private final String label;
    private int expiresAt;
    private final boolean visible;
    private PrimaryTemplateScoreStatus status;

    public PrimaryTemplateScore(
            String code,
            String title,
            String label,
            int expiresAt,
            boolean visible,
            PrimaryTemplateScoreStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.expiresAt = expiresAt;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public PrimaryTemplateScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTemplateScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryTemplateScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryTemplateScoreStatus.IN_PROGRESS || next == PrimaryTemplateScoreStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == PrimaryTemplateScoreStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryTemplateScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary template score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "primary template score", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public PrimaryTemplateScore copy() {
        return new PrimaryTemplateScore(code, title, label, expiresAt, visible, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
