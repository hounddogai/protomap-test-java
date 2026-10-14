package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One elimination slot, with what the planners need to act on it. */
public final class EliminationSlot {
    private String code;
    private String title;
    private final List<String> tags;
    private final double floorValue;
    private int sequence;
    private EliminationSlotStatus status;

    public EliminationSlot(
            String code,
            String title,
            List<String> tags,
            double floorValue,
            int sequence,
            EliminationSlotStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.floorValue = floorValue;
        this.sequence = sequence;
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

    public List<String> getTags() {
        return tags;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public EliminationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationSlotStatus status) {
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

    public boolean canMoveTo(EliminationSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == EliminationSlotStatus.PUBLISHED || next == EliminationSlotStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == EliminationSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double adjustedValue() {
        return Math.round(floorValue * (double) sequence * 100.0) / 100.0;
    }

    public EliminationSlot copy() {
        return new EliminationSlot(code, title, tags, floorValue, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
