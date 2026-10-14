package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;

/** A limit breach group. Its code is unique within a tenant. */
public final class LimitBreachGroup {
    private final String code;
    private final String label;
    private int revision;
    private final double ratio;
    private final String segment;
    private final int version;
    private LimitBreachGroupStatus status;

    public LimitBreachGroup(
            String code,
            String label,
            int revision,
            double ratio,
            String segment,
            int version,
            LimitBreachGroupStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.ratio = ratio;
        this.segment = segment;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRatio() {
        return ratio;
    }

    public String getSegment() {
        return segment;
    }

    public int getVersion() {
        return version;
    }

    public LimitBreachGroupStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachGroupStatus status) {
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

    public boolean canMoveTo(LimitBreachGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LimitBreachGroupStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LimitBreachGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "limit breach group", code);
    }

    public double adjustedTotal() {
        return Math.round((double) version * (double) revision * 100.0) / 100.0;
    }

    public LimitBreachGroup copy() {
        return new LimitBreachGroup(code, label, revision, ratio, segment, version, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
