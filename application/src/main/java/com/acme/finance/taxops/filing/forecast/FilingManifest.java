package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a filing manifest and its current status. */
public final class FilingManifest {
    private final String code;
    private final String name;
    private final double minimum;
    private final List<String> tags;
    private final String category;
    private final String timezone;
    private final String glAccount;
    private final String phone;
    private int revision;
    private final boolean pinned;
    private FilingManifestStatus status;

    public FilingManifest(
            String code,
            String name,
            double minimum,
            List<String> tags,
            String category,
            String timezone,
            String glAccount,
            String phone,
            int revision,
            boolean pinned,
            FilingManifestStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.tags = tags;
        this.category = category;
        this.timezone = timezone;
        this.glAccount = glAccount;
        this.phone = phone;
        this.revision = revision;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCategory() {
        return category;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public FilingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FilingManifestStatus status) {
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

    public boolean canMoveTo(FilingManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FilingManifestStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FilingManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "filing manifest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round(((double) revision + minimum) * 100.0) / 100.0;
    }

    public FilingManifest copy() {
        return new FilingManifest(
                code,
                name,
                minimum,
                tags,
                category,
                timezone,
                glAccount,
                phone,
                revision,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
