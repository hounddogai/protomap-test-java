package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One pending headcount plan checkpoint, with what the planners need to act on it. */
public final class PendingHeadcountPlanCheckpoint {
    private final String code;
    private final String title;
    private final int graceDays;
    private final Map<String, String> attributes;
    private int revision;
    private String locale;
    private final double principal;
    private PendingHeadcountPlanCheckpointStatus status;

    public PendingHeadcountPlanCheckpoint(
            String code,
            String title,
            int graceDays,
            Map<String, String> attributes,
            int revision,
            String locale,
            double principal,
            PendingHeadcountPlanCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.attributes = attributes;
        this.revision = revision;
        this.locale = locale;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getPrincipal() {
        return principal;
    }

    public PendingHeadcountPlanCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingHeadcountPlanCheckpointStatus status) {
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

    public boolean canMoveTo(PendingHeadcountPlanCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingHeadcountPlanCheckpointStatus.SUSPENDED || next == PendingHeadcountPlanCheckpointStatus.CLOSED;
            }
            case PENDING -> {
                return next == PendingHeadcountPlanCheckpointStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PendingHeadcountPlanCheckpointStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingHeadcountPlanCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending headcount plan checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double netExposure() {
        return Math.round((double) graceDays * principal * 100.0) / 100.0;
    }

    public PendingHeadcountPlanCheckpoint copy() {
        return new PendingHeadcountPlanCheckpoint(
                code,
                title,
                graceDays,
                attributes,
                revision,
                locale,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
