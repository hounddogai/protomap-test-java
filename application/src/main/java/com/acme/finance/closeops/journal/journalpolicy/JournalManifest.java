package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;

/** One journal manifest, with what the planners need to act on it. */
public final class JournalManifest {
    private String code;
    private String name;
    private final int attempts;
    private final boolean active;
    private final int capacity;
    private int version;
    private JournalManifestStatus status;

    public JournalManifest(
            String code,
            String name,
            int attempts,
            boolean active,
            int capacity,
            int version,
            JournalManifestStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.active = active;
        this.capacity = capacity;
        this.version = version;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public JournalManifestStatus getStatus() {
        return status;
    }

    public void setStatus(JournalManifestStatus status) {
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

    public boolean canMoveTo(JournalManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == JournalManifestStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == JournalManifestStatus.REOPENED;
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

    public void moveTo(JournalManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((double) version * (double) capacity * 100.0) / 100.0;
    }

    public JournalManifest copy() {
        return new JournalManifest(code, name, attempts, active, capacity, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
