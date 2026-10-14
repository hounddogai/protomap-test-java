package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One pending exposure target, with what the planners need to act on it. */
public final class PendingExposureTarget {
    private String code;
    private final String title;
    private final Map<String, String> attributes;
    private int createdAt;
    private String glAccount;
    private PendingExposureTargetStatus status;

    public PendingExposureTarget(
            String code,
            String title,
            Map<String, String> attributes,
            int createdAt,
            String glAccount,
            PendingExposureTargetStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.createdAt = createdAt;
        this.glAccount = glAccount;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public PendingExposureTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PendingExposureTargetStatus status) {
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

    public boolean canMoveTo(PendingExposureTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PendingExposureTargetStatus.SUSPENDED || next == PendingExposureTargetStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PendingExposureTargetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingExposureTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending exposure target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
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
        return (double) createdAt;
    }

    public PendingExposureTarget copy() {
        return new PendingExposureTarget(code, title, attributes, createdAt, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
