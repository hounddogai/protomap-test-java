package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A right of use audit. Its code is unique within a tenant. */
public final class RightOfUseAudit {
    private String code;
    private final String name;
    private final boolean visible;
    private final String timezone;
    private final int retries;
    private final boolean pinned;
    private final List<String> tags;
    private int attempts;
    private final String channel;
    private RightOfUseAuditStatus status;

    public RightOfUseAudit(
            String code,
            String name,
            boolean visible,
            String timezone,
            int retries,
            boolean pinned,
            List<String> tags,
            int attempts,
            String channel,
            RightOfUseAuditStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.timezone = timezone;
        this.retries = retries;
        this.pinned = pinned;
        this.tags = tags;
        this.attempts = attempts;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getChannel() {
        return channel;
    }

    public RightOfUseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseAuditStatus status) {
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

    public boolean canMoveTo(RightOfUseAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RightOfUseAuditStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == RightOfUseAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(((double) retries - (double) attempts) * 100.0) / 100.0;
    }

    public RightOfUseAudit copy() {
        return new RightOfUseAudit(code, name, visible, timezone, retries, pinned, tags, attempts, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
