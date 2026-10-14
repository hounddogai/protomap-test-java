package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;

/** One template profile, with what the planners need to act on it. */
public final class TemplateProfile {
    private String code;
    private final String title;
    private int version;
    private final double score;
    private int limit;
    private final boolean visible;
    private final double minimum;
    private int expiresAt;
    private final double amount;
    private TemplateProfileStatus status;

    public TemplateProfile(
            String code,
            String title,
            int version,
            double score,
            int limit,
            boolean visible,
            double minimum,
            int expiresAt,
            double amount,
            TemplateProfileStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.score = score;
        this.limit = limit;
        this.visible = visible;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.amount = amount;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public TemplateProfileStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateProfileStatus status) {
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

    public boolean canMoveTo(TemplateProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplateProfileStatus.IN_PROGRESS || next == TemplateProfileStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == TemplateProfileStatus.COMPLETED || next == TemplateProfileStatus.CANCELLED;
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

    public void moveTo(TemplateProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveExposure() {
        return Math.round((double) version * minimum * 100.0) / 100.0;
    }

    public TemplateProfile copy() {
        return new TemplateProfile(code, title, version, score, limit, visible, minimum, expiresAt, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
