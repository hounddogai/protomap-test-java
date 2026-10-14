package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling right of use record as the right of use team keeps it. */
public final class RollingRightOfUseRecord {
    private String code;
    private String title;
    private final double floorValue;
    private final List<String> tags;
    private int createdAt;
    private double ceiling;
    private final boolean pinned;
    private RollingRightOfUseRecordStatus status;

    public RollingRightOfUseRecord(
            String code,
            String title,
            double floorValue,
            List<String> tags,
            int createdAt,
            double ceiling,
            boolean pinned,
            RollingRightOfUseRecordStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.tags = tags;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.pinned = pinned;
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

    public double getFloorValue() {
        return floorValue;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public boolean isPinned() {
        return pinned;
    }

    public RollingRightOfUseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRightOfUseRecordStatus status) {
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

    public boolean canMoveTo(RollingRightOfUseRecordStatus next) {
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingRightOfUseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling right of use record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling right of use record", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round(ceiling * (double) createdAt * 100.0) / 100.0;
    }

    public RollingRightOfUseRecord copy() {
        return new RollingRightOfUseRecord(code, title, floorValue, tags, createdAt, ceiling, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
