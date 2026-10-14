package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched attestation target. Its code is unique within a tenant. */
public final class BatchedAttestationTarget {
    private String code;
    private String label;
    private int version;
    private final List<String> tags;
    private String name;
    private BatchedAttestationTargetStatus status;

    public BatchedAttestationTarget(
            String code,
            String label,
            int version,
            List<String> tags,
            String name,
            BatchedAttestationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.tags = tags;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BatchedAttestationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAttestationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedAttestationTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedAttestationTargetStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == BatchedAttestationTargetStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedAttestationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched attestation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched attestation target", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) version;
    }

    public BatchedAttestationTarget copy() {
        return new BatchedAttestationTarget(code, label, version, tags, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
