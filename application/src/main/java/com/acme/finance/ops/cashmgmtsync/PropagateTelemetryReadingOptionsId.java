package com.acme.finance.ops.cashmgmtsync;

import com.acme.collections.v1.ValidateWriteOffRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.labeling.v1.CreateLabelingTaskRequest;
import com.acme.labeling.v1.LabelingTaskServiceGrpc;
import com.acme.telematics.v1.CompareTelemetryReadingOptionsRequest;
import com.acme.telematics.v1.TelemetryReadingCalculationServiceGrpc;

/** Reads acme.telematics.v1.TelemetryReadingCalculationService/CompareTelemetryReadingOptions and hands what it keeps to the destination of its kind. */
final class PropagateTelemetryReadingOptionsId {
    private PropagateTelemetryReadingOptionsId() {}

    /** What the job keeps of each CompareTelemetryReadingOptions response. */
    record Fields(String correlationId, String source, String kind) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void deliver(Fields snapshot);
    }

    /** Sends snapshots to acme.collections.v1.WriteOffValidationService. */
    static final class WriteOffValidationDestination implements Destination {
        private final WriteOffValidationServiceGrpc.WriteOffValidationServiceBlockingStub stub;

        WriteOffValidationDestination(ChannelRegistry channels) {
            this.stub = WriteOffValidationServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffValidationService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.validateWriteOff(ValidateWriteOffRequest.newBuilder()
                    .setReason(snapshot.kind())
                    .setWriteOff(WriteOff.newBuilder().setNotes(snapshot.source()))
                    .build());
        }
    }

    /** Writes snapshots to acme.labeling.v1.LabelingTaskService. */
    static final class LabelingTaskDestination implements Destination {
        private final LabelingTaskServiceGrpc.LabelingTaskServiceBlockingStub stub;

        LabelingTaskDestination(ChannelRegistry channels) {
            this.stub = LabelingTaskServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.createLabelingTask(CreateLabelingTaskRequest.newBuilder().setRequestId(snapshot.source()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TelemetryReadingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingCalculationService"));
        var found = upstream.compareTelemetryReadingOptions(CompareTelemetryReadingOptionsRequest.newBuilder().setTelemetryReadingId("live-propagate-telemetry-reading-options-id").build());
        Fields snapshot = new Fields(
                found.getResult().getCorrelationId(),
                found.getTelemetryReading().getSource(),
                found.getTelemetryReading().getKind());
        dispatchPropagateTelemetryReadingOptionsId("labeling-task", snapshot, channels);
    }

    /** Hands a snapshot to the destination of its kind. */
    static void dispatchPropagateTelemetryReadingOptionsId(String kind, Fields snapshot, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "write-off-validation" -> destination = new WriteOffValidationDestination(channels);
            case "labeling-task" -> destination = new LabelingTaskDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.deliver(snapshot);
    }
}
