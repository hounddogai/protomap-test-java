package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched lease milestone as the lease team keeps it. */
public final class BatchedLeaseMilestone {
    private final String code;
    private final String title;
    private final double rate;
    private final String country;
    private final String locale;
    private int updatedAt;
    private final String name;
    private int version;
    private final List<String> tags;
    private final double floorValue;
    private BatchedLeaseMilestoneStatus status;

    public BatchedLeaseMilestone(
            String code,
            String title,
            double rate,
            String country,
            String locale,
            int updatedAt,
            String name,
            int version,
            List<String> tags,
            double floorValue,
            BatchedLeaseMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.country = country;
        this.locale = locale;
        this.updatedAt = updatedAt;
        this.name = name;
        this.version = version;
        this.tags = tags;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public String getLocale() {
        return locale;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public BatchedLeaseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLeaseMilestoneStatus status) {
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

    public boolean canMoveTo(BatchedLeaseMilestoneStatus next) {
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
                return next == BatchedLeaseMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BatchedLeaseMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedLeaseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched lease milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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
        return Math.round(((double) version - rate) * 100.0) / 100.0;
    }

    public BatchedLeaseMilestone copy() {
        return new BatchedLeaseMilestone(
                code,
                title,
                rate,
                country,
                locale,
                updatedAt,
                name,
                version,
                tags,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
