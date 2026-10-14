package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One weighted renewal agreement, with what the planners need to act on it. */
public final class WeightedRenewalAgreement {
    private String code;
    private String title;
    private int durationMinutes;
    private final boolean visible;
    private final List<String> tags;
    private int createdAt;
    private WeightedRenewalAgreementStatus status;

    public WeightedRenewalAgreement(
            String code,
            String title,
            int durationMinutes,
            boolean visible,
            List<String> tags,
            int createdAt,
            WeightedRenewalAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.visible = visible;
        this.tags = tags;
        this.createdAt = createdAt;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isVisible() {
        return visible;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public WeightedRenewalAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRenewalAgreementStatus status) {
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

    public boolean canMoveTo(WeightedRenewalAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == WeightedRenewalAgreementStatus.REJECTED || next == WeightedRenewalAgreementStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == WeightedRenewalAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WeightedRenewalAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted renewal agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round(((double) createdAt - (double) durationMinutes) * 100.0) / 100.0;
    }

    public WeightedRenewalAgreement copy() {
        return new WeightedRenewalAgreement(code, title, durationMinutes, visible, tags, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
